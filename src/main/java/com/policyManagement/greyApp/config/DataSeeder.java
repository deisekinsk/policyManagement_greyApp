package com.policyManagement.greyApp.config;

import com.policyManagement.greyApp.entity.*;
import com.policyManagement.greyApp.repository.CustomerRepository;
import com.policyManagement.greyApp.repository.PolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final PolicyRepository policyRepository;
    private final Random random = new Random();

    @Override
    public void run(String... args) {

        if (customerRepository.count() > 0) {
            return;
        }

        // Create and save mock customers
        Customer customer01 = createCustomer(
                "Cliente 01",
                "11111111111",
                "cliente01@example.com",
                "Rua A",
                "100"
        );

        Customer customer02 = createCustomer(
                "Cliente 02",
                "22222222222",
                "cliente02@example.com",
                "Rua B",
                "200"
        );

        createCustomer(
                "Cliente 03",
                "33333333333",
                "cliente03@example.com",
                "Rua C",
                "300"
        );

        // Create and save mock policies
        createPolicy(customer01, "POL-2026-001");
        createPolicy(customer01, "POL-2026-002");
        createPolicy(customer02, "POL-2026-003");
    }

    private Customer createCustomer(
            String name,
            String idCardNumber,
            String email,
            String streetName,
            String number
    ) {
        Customer customer = Customer.builder()
                .name(name)
                .idCardNumber(idCardNumber)
                .email(email)
                .registerDate(LocalDateTime.now())
                .build();

        PhysicalAddress address = PhysicalAddress.builder()
                .streetName(streetName)
                .number(number)
                .city("Ubatuba")
                .state("SP")
                .country("Brasil")
                .build();

        address.setCustomer(customer);
        customer.setPhysicalAddress(address);

        return customerRepository.save(customer);
    }

    private void createPolicy(Customer customer, String policyNumber) {

        BigDecimal policyValue = randomPolicyValue();

        Policy policy = Policy.builder()
                .policyNumber(policyNumber)
                .policyValue(policyValue)
                .policyAward(randomPolicyAward(policyValue))
                .effectiveDate(LocalDate.now())
                .expiryDate(LocalDate.now().plusYears(1))
                .policyType(randomEnum(PolicyType.class))
                .policyStatus(randomEnum(PolicyStatus.class))
                .customer(customer)
                .build();

        policyRepository.save(policy);
    }

    /**
     * Selects a random constant from the specified enum class.
     *
     * <p>Retrieves all available constants from the enum and
     * randomly selects one. Each constant has an equal
     * probability of being selected.
     *
     * <p>This generic method can be reused with different enum
     * types, such as {@code PolicyType} and {@code PolicyStatus},
     * to generate varied mock data.
     *
     * @param <T> the enum type
     * @param enumClass the class object representing the enum
     * @return a randomly selected enum constant
     * @throws NullPointerException if the enum class is null
     * @throws IllegalArgumentException if the enum has no constants
     */
    private <T extends Enum<?>> T randomEnum(Class<T> enumClass) {

        T[] values = enumClass.getEnumConstants();

        if (values.length == 0) {
            throw new IllegalArgumentException(
                    "Enum must contain at least one constant"
            );
        }

        return values[random.nextInt(values.length)];
    }

    private BigDecimal randomPolicyValue() {

        int value = random.nextInt(10_000, 200_001);

        return BigDecimal.valueOf(value);
    }

    private BigDecimal randomPolicyAward(BigDecimal policyValue) {

        double percentage = random.nextDouble(0.01, 0.05);

        return policyValue
                .multiply(BigDecimal.valueOf(percentage))
                .setScale(2, RoundingMode.HALF_UP);
    }
}