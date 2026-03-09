package com.example.web_ban_sach.dao;

import com.example.web_ban_sach.entity.HinhAnh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path="hinh-anh")
public interface HinhAnhRepository extends JpaRepository<HinhAnh, Integer> {

}
