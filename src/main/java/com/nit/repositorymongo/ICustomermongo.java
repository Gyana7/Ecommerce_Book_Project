package com.nit.repositorymongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.nit.mongoEntity.Customermongo;
@Repository
public interface ICustomermongo extends MongoRepository<Customermongo, Integer> {

}
