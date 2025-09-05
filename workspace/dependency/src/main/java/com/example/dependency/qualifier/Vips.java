package com.example.dependency.qualifier;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("vips")
public class Vips implements Restaurant {
    @Override

    public boolean getCheck() {
        return false;
    }
}
