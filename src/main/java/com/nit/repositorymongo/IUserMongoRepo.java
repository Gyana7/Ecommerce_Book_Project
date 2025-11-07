package com.nit.repositorymongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.nit.mongoEntity.UserRegistermongo;

@Repository
public interface IUserMongoRepo extends MongoRepository<UserRegistermongo, Integer> {

}
