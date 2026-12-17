package com.esha.multitier.api;

import java.time.Instant;

public record Item(lond id, String name, Instant createdAt){
}