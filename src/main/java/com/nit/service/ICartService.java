package com.nit.service;

import java.util.List;

import com.nit.entity.AddToCartEntity;

public interface ICartService {

 public AddToCartEntity addToCart(Integer customerid, Long bookid, Integer quantity);

 public void removeItemsTocart(Integer cartid,Integer quantity);

 public List<AddToCartEntity> getAllCartDetails();

}
