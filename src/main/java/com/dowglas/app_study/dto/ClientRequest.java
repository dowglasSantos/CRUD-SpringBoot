package com.dowglas.app_study.dto;

import java.io.Serializable;

public record ClientRequest(String name, String email) implements Serializable {}
