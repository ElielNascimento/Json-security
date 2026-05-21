package com.products.prod2.services;

import com.products.prod2.models.Cliente;
import com.products.prod2.repositories.ClienteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepo clienteRepo;

    public List<Cliente> clienteList(){
        return  clienteRepo.findAll();
    }
    public Cliente criar(Cliente cliente){
    return clienteRepo.save(cliente);
    }
}
