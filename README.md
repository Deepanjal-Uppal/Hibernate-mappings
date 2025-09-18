# Hibernate Mappings

This project demonstrates advanced Hibernate and JPA mapping techniques using Spring Boot. It includes examples of:

- `@Embeddable`
- `@OneToOne`
- `@OneToMany`
- `@ManyToOne`
- `@ManyToMany`

## Features

- Customer creation and listing with associated orders and products
- User creation with embedded profile information
- Product and category management with many-to-many relationships
- Order and order item management with cascading and orphan removal
- DTO mapping for clean API responses

## Technologies Used

- Java
- Spring Boot
- Hibernate / JPA
- Maven
- H2 / MySQL (configurable)

## Theory

This project demonstrates various Hibernate and JPA mapping strategies using Spring Boot. Below are the key concepts implemented:

```markdown
- `@Embeddable`: Used to define a class (like `Address`) whose fields are embedded into another entity rather than stored in a separate table.
- `@OneToOne`: Establishes a one-to-one relationship between two entities (e.g., `User` ↔ `Profile`). The owning side uses `@JoinColumn` with `unique = true` to enforce strict 1:1 mapping. The inverse side uses `mappedBy`.
- `@OneToMany`: Maps a one-to-many relationship where one entity is related to many others (e.g., `CustomerOrder` → `OrderItem`). Often used with `mappedBy` to define bidirectional relationships.
- `@ManyToOne`: Represents the many-to-one side of a relationship, typically the owning side (e.g., `OrderItem` → `CustomerOrder`, `OrderItem` → `Product`, `Profile` → `User`).
- `@ManyToMany`: Defines a many-to-many relationship between entities (e.g., `Product` ↔ `Category`). Bidirectional mappings use `mappedBy` to indicate the inverse side, and `@JoinTable` to customize the join table.
- Cascade & Orphan Removal: Automatically propagate persistence operations and remove orphaned child entities (e.g., `User` → `Profile`, `CustomerOrder` → `OrderItem`).
- FetchType.LAZY: Improves performance by loading related entities only when accessed.
- DTO Mapping: Separates entity logic from API representation using Data Transfer Objects and a custom `DTOMapper`.
- Spring Data JPA: Simplifies database operations using repository interfaces.
- Validation: Ensures data integrity using `@Validated`, `@NotBlank`, and `@Email` annotations.
- Jackson Annotations: Prevents infinite recursion in JSON serialization using `@JsonManagedReference` and `@JsonBackReference`.
- Timestamps: Automatically track creation and update times using Hibernate's `@CreationTimestamp` and `@UpdateTimestamp`.
