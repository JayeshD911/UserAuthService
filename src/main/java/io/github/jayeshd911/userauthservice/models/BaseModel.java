package io.github.jayeshd911.userauthservice.models;

import java.util.Date;
import jakarta.persistence.*;

@MappedSuperclass

public abstract class BaseModel {
    private Long id;
    private Date createdAt;
    private Date lastUpdatedAt;

    private State state;
}
