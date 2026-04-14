package com.estudojava.user_api.converter;

import com.estudojava.user_api.dto.UserDTO;
import com.estudojava.user_api.model.User;

public class DTOConverter {

    public static UserDTO convert(User user ) {

        UserDTO userDTO = new UserDTO();
        userDTO.setNome( user.getNome() );
        userDTO.setEndereco( user.getEndereco() );
        userDTO.setCpf( user.getCpf() );
        userDTO.setKey(user.getKey());
        userDTO.setEmail( user.getEmail() );
        userDTO.setTelefone( user.getTelefone() );
        userDTO.setDataCadastro( user.getDataCadastro() );
        return userDTO;
    }
}
