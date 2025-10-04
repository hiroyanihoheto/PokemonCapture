package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;


public interface PokemonResultRepository extends JpaRepository<PokemonResult, String> {
	void deleteById(String name);
}
