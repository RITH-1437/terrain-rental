package com.example.terrain_rental;

import com.example.terrain_rental.entity.Terrain;
import com.example.terrain_rental.repository.BookingRepository;
import com.example.terrain_rental.repository.TerrainRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class TerrainRentalApplicationTests {

	@Autowired
	private TerrainRepository terrainRepository;

	@Autowired
	private BookingRepository bookingRepository;

	@Test
	void contextLoads() {
		assertTrue(terrainRepository.count() >= 1);
		assertTrue(bookingRepository.count() >= 1);
	}

	@Test
	void terrainCrudWorks() {
		Terrain t = new Terrain();
		t.setOwnerId(10L);
		t.setTitle("Test Pitch");
		t.setLocation("Phnom Penh");
		t.setAreaSize(new BigDecimal("250.00"));
		t.setPricePerDay(new BigDecimal("75.00"));

		Terrain saved = terrainRepository.save(t);
		assertNotNull(saved.getId());
		assertEquals("Test Pitch", terrainRepository.findById(saved.getId()).orElseThrow().getTitle());

		terrainRepository.deleteById(saved.getId());
		assertTrue(terrainRepository.findById(saved.getId()).isEmpty());
	}
}
