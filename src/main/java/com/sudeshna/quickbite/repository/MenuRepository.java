package com.sudeshna.quickbite.repository;

import com.sudeshna.quickbite.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import static org.hibernate.boot.model.NamedEntityGraphDefinition.Source.JPA;

public interface MenuRepository extends JpaRepository <Menu, Long> {

}
