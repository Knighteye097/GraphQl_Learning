package com.udemyCourse.graphQL.demoGraphQL.component.fake;

import com.netflix.dgs.codegen.generated.DgsConstants;
import com.netflix.dgs.codegen.generated.types.AuthorFilter;
import com.netflix.dgs.codegen.generated.types.MobileApp;
import com.netflix.dgs.codegen.generated.types.MobileAppFilter;
import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.InputArgument;
import com.udemyCourse.graphQL.demoGraphQL.datasource.fake.FakeMobileAppDataSoruce;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@DgsComponent
public class FakeMobileAppDataResolver {
    @DgsData(
            parentType = DgsConstants.QUERY_TYPE,
            field = DgsConstants.QUERY.MobileApps
    )
    public List<MobileApp> getMobileApps(@InputArgument(name = "mobileAppFilter",
            collectionType = MobileAppFilter.class) Optional<MobileAppFilter> mobileAppFilterOptional) {

        List<MobileApp> apps = FakeMobileAppDataSoruce.MOBILE_APP_LIST;

        if (mobileAppFilterOptional.isEmpty()) {
            return apps;
        }

        MobileAppFilter filter = mobileAppFilterOptional.get();

        return apps.stream()
                .filter(app -> matchesFilter(app, filter))
                .collect(Collectors.toList());
    }

    private boolean matchesFilter(MobileApp app, MobileAppFilter filter) {
        if (filter.getName() != null && (app.getName() == null ||
                !app.getName().equalsIgnoreCase(filter.getName()))) {
            return false;
        }

        if (filter.getVersion() != null && (app.getVersion() == null ||
                !app.getVersion().equalsIgnoreCase(filter.getVersion()))) {
            return false;
        }

        if (filter.getPlatform() != null) {
            List<String> platforms = app.getPlatform();
            if (platforms == null || platforms.stream().noneMatch(p -> p.equalsIgnoreCase(filter.getPlatform()))) {
                return false;
            }
        }

        AuthorFilter authorFilter = filter.getAuthor();
        if (authorFilter != null && authorFilter.getName() != null) {
            if (app.getAuthor() == null || app.getAuthor().getName() == null ||
                    !app.getAuthor().getName().equalsIgnoreCase(authorFilter.getName())) {
                return false;
            }
        }

        return true;
    }
}
