package com.udemyCourse.graphQL.demoGraphQL.datasource.fake;

import com.netflix.dgs.codegen.generated.types.Address;
import com.netflix.dgs.codegen.generated.types.Author;
import com.netflix.dgs.codegen.generated.types.MobileApp;
import com.netflix.dgs.codegen.generated.types.MobileAppCategory;
import jakarta.annotation.PostConstruct;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

@Configuration
public class FakeMobileAppDataSoruce {

    @Autowired
    Faker faker;

    public static final List<MobileApp> MOBILE_APP_LIST = new ArrayList<>();

    private List<Address> generateAddresses() {
        List<Address> addresses = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            addresses.add(new Address.Builder()
                    .street(faker.address().streetAddress())
                    .city(faker.address().city())
                    .country(faker.address().country())
                    .zipCode(faker.address().zipCode())
                    .build());
        }
        return addresses;
    }

    private Author getFakeAuthor(List<Address> addresses) {
        return new Author.Builder()
                .name(faker.name().fullName())
                .originCountry(faker.country().name())
                .addresses(addresses)
                .build();
    }

    private List<String> generatePlatforms() {
        String[] candidates = {"Android", "iOS", "Web", "Windows", "Linux"};
        Set<String> chosen = new HashSet<>();
        int count = faker.number().numberBetween(1, 4); // 1..3 platforms
        while (chosen.size() < count) {
            chosen.add(faker.options().option(candidates));
        }
        return new ArrayList<>(chosen);
    }

    @PostConstruct
    private void initMobileAppList() throws MalformedURLException {
        for (int i = 0; i < 20; i++) {
            List<Address> addresses = generateAddresses();
            Author author = getFakeAuthor(addresses);
            List<String> platforms = generatePlatforms();

            String version = String.format("%d.%d.%d",
                    faker.number().numberBetween(0, 10),
                    faker.number().numberBetween(0, 10),
                    faker.number().numberBetween(0, 10));

            int daysAgo = faker.number().numberBetween(0, 3650); // up to 10 years ago
            LocalDate releaseDate = LocalDate.now().minusDays(daysAgo);

            int downloads = faker.number().numberBetween(0, 1_000_000);

            MOBILE_APP_LIST.add(new MobileApp.Builder()
                    .name(faker.app().name())
                    .version(version)
                    .platform(platforms)
                    .author(author)
                    .appId(UUID.randomUUID().toString())
                    .releaseDate(releaseDate)
                    .noOfDownloads(downloads)
                    .homepage(new URL(faker.internet().url()))
                    .category(MobileAppCategory.values()[faker.random().nextInt(MobileAppCategory.values().length)])
                    .build());
        }
    }
}
