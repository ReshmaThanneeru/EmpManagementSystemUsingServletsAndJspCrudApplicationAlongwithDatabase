package model;

public record Address(
        String streetName,
        String city,
        String state,
        String pincode,
        String country,
        String doorNumber
) {
}
