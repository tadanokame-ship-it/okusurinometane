package jp.co.developersb.dto.chapter3_dto;

public record OrderForm(
            String drinkName,
            String size,
            int price,
            boolean ice
) {}
