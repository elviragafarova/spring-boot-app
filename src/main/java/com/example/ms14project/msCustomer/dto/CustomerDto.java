package com.example.ms14project.msCustomer.dto;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CustomerDto {
    private String name;
    private String surname;
    private Long age;
    private OrderDto orderDto;

    @Override
    public String toString() {
        return "CustomerDto{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                ", orderDto=" + orderDto +
                '}';
    }
}
