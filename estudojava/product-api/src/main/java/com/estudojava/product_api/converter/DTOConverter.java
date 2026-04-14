package com.estudojava.product_api.converter;


import com.estudojava.product_api.dto.CategoryDTO;
import com.estudojava.product_api.dto.ProductDTO;
import com.estudojava.product_api.model.Category;
import com.estudojava.product_api.model.Product;


public class DTOConverter {

    public static CategoryDTO convert( Category category ) {

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId( category.getId() );
        categoryDTO.setNome( category.getNome() );
        return categoryDTO;
    }


    public static ProductDTO convert( Product product ) {

        ProductDTO productDTO = new ProductDTO();
        productDTO.setNome( product.getNome() );
        productDTO.setPreco( product.getPreco() );
        if ( product.getCategory() != null ) {
            productDTO
                .setCategory(
                    DTOConverter.convert( product.getCategory() ) );
        }
        return productDTO;
    }
}
