package com.udemyCourse.graphQL.demoGraphQL.datasource.fake;

import com.netflix.dgs.codegen.generated.types.Cat;
import com.netflix.dgs.codegen.generated.types.Dog;
import com.netflix.dgs.codegen.generated.types.Pet;
import com.netflix.dgs.codegen.generated.types.PetFoodType;
import jakarta.annotation.PostConstruct;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Configuration
public class FakePetDataSource {

    @Autowired
    Faker faker;

    public static final List<Pet> PET_LIST = new ArrayList<>();

    @PostConstruct
    private void initPetList() {
        Random rnd = new Random();
        for (int i = 0; i < 20; i++) {
            boolean isDog = rnd.nextBoolean();

            String name = faker.name().firstName();
            String breed = faker.animal().name(); // general animal name as breed substitute
            PetFoodType food = PetFoodType.values()[rnd.nextInt(PetFoodType.values().length)];

            if (isDog) {
                int barkVolume = faker.number().numberBetween(0, 101);
                Dog dog = new Dog.Builder()
                        .name(name)
                        .food(food)
                        .breed(breed)
                        .barkVolume(barkVolume)
                        .build();
                PET_LIST.add(dog);
            } else {
                int livesLeft = faker.number().numberBetween(1, 10);
                Cat cat = new Cat.Builder()
                        .name(name)
                        .food(food)
                        .breed(breed)
                        .livesLeft(livesLeft)
                        .build();
                PET_LIST.add(cat);
            }
        }
    }
}