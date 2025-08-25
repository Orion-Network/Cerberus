package fr.dandelion.filter;

import java.util.Set;
import java.util.stream.Collectors;

public class BlacklistFilter implements PlayerFilter {
    private final Set<String> list;

    public BlacklistFilter(Set<String> list) {
        this.list = list.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
    }

    @Override
    public boolean isAllowed(String username) {
        return !list.contains(username.toLowerCase());
    }
}

