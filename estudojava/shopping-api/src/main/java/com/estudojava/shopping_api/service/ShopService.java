package com.estudojava.shopping_api.service;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.estudojava.shopping_api.converter.DTOConverter;
import com.estudojava.shopping_api.dto.ItemDTO;
import com.estudojava.shopping_api.dto.ShopDTO;
import com.estudojava.shopping_api.dto.ShopReportDTO;
import com.estudojava.shopping_api.model.Shop;
import com.estudojava.shopping_api.repository.ReportRepository;
import com.estudojava.shopping_api.repository.ShopRepository;
import com.estudojava.shopping_client.dto.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


@Service
public class ShopService {

    private final ShopRepository shopRepository;

    private final ProductService productService;

    private final UserService userService;

    private final ReportRepository reportRepository;

    public ShopService(
        ShopRepository shopRepository,
        ProductService productService,
        UserService userService,
        @Qualifier( "reportRepositoryImpl" ) ReportRepository reportRepository ) {

        this.shopRepository = shopRepository;
        this.productService = productService;
        this.userService = userService;
        this.reportRepository = reportRepository;
    }


    public List< ShopDTO > getAll() {

        List< Shop > shops = shopRepository.findAll();
        return shops
            .stream()
            .map( ShopDTO::convert )
            .collect( Collectors.toList() );
    }


    public List< ShopDTO > getByUser( String userIdentifier ) {

        List< Shop > shops = shopRepository
            .findAllByUserIdentifier( userIdentifier );

        return shops
            .stream()
            .map( ShopDTO::convert )
            .collect( Collectors.toList() );
    }


    public List< ShopDTO > getByDate( ShopDTO shopDTO ) {

        List< Shop > shops = shopRepository
            .findAllByDateGreaterThan( shopDTO.getDate() );
        return shops
            .stream()
            .map( ShopDTO::convert )
            .collect( Collectors.toList() );
    }


    public ShopDTO findById( long ProductId ) {

        Optional< Shop > shop = shopRepository
            .findById( ProductId );
        if ( shop.isPresent() ) {
            return ShopDTO.convert( shop.get() );
        }
        return null;
    }


    public ShopDTO save( ShopDTO shopDTO, String key ) {

        if ( userService
            .getUserByCpf( shopDTO.getUserIdentifier(), key ) == null ) {
            return null;
        }
        if ( !validateProducts( shopDTO.getItems() ) ) {
            return null;
        }
        shopDTO
            .setTotal(
                shopDTO
                    .getItems()
                    .stream()
                    .map( x -> x.getPrice() )
                    .reduce( (float) 0, Float::sum ) );
        Shop shop = Shop.convert( shopDTO );
        shop.setDate( LocalDateTime.now() );
        shop = shopRepository.save( shop );
        return DTOConverter.convert( shop );
    }


    private boolean validateProducts( List< ItemDTO > items ) {

        for ( ItemDTO item : items ) {
            ProductDTO productDTO = productService
                .getProductByIdentifier(
                    item.getProductIdentifier() );
            if ( productDTO == null ) {
                return false;
            }
            item.setPrice( productDTO.getPreco() );
        }
        return true;
    }


    public List< ShopDTO > getShopsByFilter(
        LocalDate dataInicio,
        LocalDate dataFim,
        Float valorMinimo ) {

        List< Shop > shops =
            reportRepository
                .getShopByFilters( dataInicio, dataFim, valorMinimo );
        return shops
            .stream()
            .map( ShopDTO::convert )
            .collect( Collectors.toList() );
    }


    public ShopReportDTO getReportByDate(
        LocalDate dataInicio,
        LocalDate dataFim ) {

        return reportRepository
            .getReportByDate( dataInicio, dataFim );
    }
}
