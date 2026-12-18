package com.hautlesbas.dto;
import java.util.List;
public record VenteRequest(String client, List<ChaussetteRef> chaussettes) { }