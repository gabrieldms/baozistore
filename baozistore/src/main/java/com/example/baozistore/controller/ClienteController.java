package com.example.baozistore.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.baozistore.model.Cliente;
import com.example.baozistore.repository.ClienteRepository;

@RestController
@RequestMapping({"/clientes"})
public class ClienteController {

 private ClienteRepository repository;

 ClienteController(ClienteRepository clienteRepository){
  this.repository = clienteRepository;
 }

 @GetMapping
 public List<?> findAll(){
  return repository.findAll();
 }

 @GetMapping(path={"/{id}"})
 public ResponseEntity<?> findById(@PathVariable long id){
  return repository.findById(id)
   .map(record -> ResponseEntity.ok().body(record))
   .orElse(ResponseEntity.notFound().build());
 }

 @PostMapping
 public Cliente create(@RequestBody Cliente cliente){
  return repository.save(cliente);
 }

 @DeleteMapping(path={"/{id}"})
 public ResponseEntity<?> delete(@PathVariable long id){
  return repository.findById(id)
   .map(record ->{
    repository.deleteById(id);
    return ResponseEntity.ok().build();
   }).orElse(ResponseEntity.notFound().build());
 }

}