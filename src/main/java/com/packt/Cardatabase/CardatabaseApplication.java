package com.packt.Cardatabase;

import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure
        .SpringBootApplication;

import org.springframework.security.crypto.password
        .PasswordEncoder;

import com.packt.Cardatabase.domain.AppUser;
import com.packt.Cardatabase.domain.AppUserRepository;

import com.packt.Cardatabase.domain.Car;
import com.packt.Cardatabase.domain.CarRepository;

import com.packt.Cardatabase.domain.Owner;
import com.packt.Cardatabase.domain.OwnerRepository;

@SpringBootApplication
public class CardatabaseApplication
        implements CommandLineRunner {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    CardatabaseApplication.class
            );

    private final CarRepository repository;

    private final OwnerRepository orepository;

    private final AppUserRepository urepository;

    private final PasswordEncoder passwordEncoder;

    public CardatabaseApplication(
            CarRepository repository,
            OwnerRepository orepository,
            AppUserRepository urepository,
            PasswordEncoder passwordEncoder) {

        this.repository = repository;

        this.orepository = orepository;

        this.urepository = urepository;

        this.passwordEncoder =
                passwordEncoder;
    }

    public static void main(String[] args) {

        SpringApplication.run(
                CardatabaseApplication.class,
                args
        );
    }

    @Override
    public void run(String... args)
            throws Exception {

        // Owners
        Owner owner1 =
                new Owner(
                        "John",
                        "Johnson"
                );

        Owner owner2 =
                new Owner(
                        "Mary",
                        "Robinson"
                );

        orepository.saveAll(
                Arrays.asList(
                        owner1,
                        owner2
                )
        );

        // Cars
        repository.save(
                new Car(
                        "Ford",
                        "Mustang",
                        "Red",
                        "ADF-1121",
                        2023,
                        59000,
                        owner1
                )
        );

        repository.save(
                new Car(
                        "Nissan",
                        "Leaf",
                        "White",
                        "SSJ-3002",
                        2020,
                        29000,
                        owner2
                )
        );

        repository.save(
                new Car(
                        "Toyota",
                        "Prius",
                        "Silver",
                        "KKO-0212",
                        2022,
                        39000,
                        owner2
                )
        );

        // Output cars
        for (Car car :
                repository.findAll()) {

            logger.info(
                    "brand: {}, model: {}",
                    car.getBrand(),
                    car.getModel()
            );
        }

        // Security users

        urepository.save(
                new AppUser(
                        "user",
                        passwordEncoder
                                .encode("user"),
                        "USER"
                )
        );

        urepository.save(
                new AppUser(
                        "admin",
                        passwordEncoder
                                .encode("admin"),
                        "ADMIN"
                )
        );

        logger.info(
                "Security users created"
        );
    }
}