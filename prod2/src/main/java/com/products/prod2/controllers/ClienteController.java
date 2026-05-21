package com.products.prod2.controllers;

import com.products.prod2.models.Cliente;
import com.products.prod2.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> clienteList(){
        return  clienteService.clienteList();
    }

    @PostMapping
    public Cliente criar(@RequestBody Cliente cliente){
        return  clienteService.criar(cliente);
    }

}
