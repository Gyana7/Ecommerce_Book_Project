package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.UserPhoto;
@Repository
public interface IFilesuploadRepo extends JpaRepository<UserPhoto, Integer> {

}
