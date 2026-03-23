package com.example.baozistore.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.baozistore.model.Pedido;
import com.example.baozistore.repository.PedidoRepository;

@RestController
@RequestMapping({"/pedidos"})
public class PedidoController {

 private PedidoRepository repository;

 PedidoController(PedidoRepository pedidoRepository){
  this.repository = pedidoRepository;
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
 public Pedido create(@RequestBody Pedido pedido){
  return repository.save(pedido);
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