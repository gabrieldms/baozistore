package com.example.baozistore.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.baozistore.model.Produto;
import com.example.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping({"/produtos"})
public class ProdutoController {

 private ProdutoRepository repository;

 ProdutoController(ProdutoRepository produtoRepository){
  this.repository = produtoRepository;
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
 public Produto create(@RequestBody Produto produto){
  return repository.save(produto);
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