package jp.co.developersb.dto.chapter7_dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductForm7 {

    @NotBlank(message = "日付は必須です")
    private String recordDate;

    @NotNull(message = "朝の服用は必須です")
    @Min(value = 0, message = "朝の服用は0以上で入力してください")
    private Integer morningTaken;

    @NotNull(message = "昼の服用は必須です")
    @Min(value = 0, message = "昼の服用は0以上で入力してください")
    private Integer noonTaken;

    private boolean nightTaken;
    private String memo;
}
