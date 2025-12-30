package com.amigoscode.book;

/**
 * Book domain record.
 *
 * Using Java records provides:
 * - Immutable data carrier
 * - Auto-generated constructor, getters, equals, hashCode, toString
 * - Compact syntax for data classes
 *
 * In a real application, this would typically be a JPA entity
 * with @Entity annotation and database mappings.
 *
 * @param name The name/title of the book
 */
public record Book(String name) {
}
