package net.eepyboba.nyatv.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/v1/anilist")
public class AniListTrending {

    private final RestClient restClient = RestClient.create();

    @GetMapping(value = "/trending", produces = "application/json")
    public String index() {
        String payload = """
            {
                "query": "query { Page(page: 1, perPage: 10) { media(sort: TRENDING_DESC, type: ANIME) { id title { romaji english native } coverImage { extraLarge large color } bannerImage description(asHtml: false) format status episodes duration season seasonYear averageScore popularity genres trailer { id site thumbnail } startDate { year month day } } } }"
            }
        """;

        return restClient.post()
                .uri("https://graphql.anilist.co")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(payload)
                .retrieve()
                .body(String.class);
    }
}
