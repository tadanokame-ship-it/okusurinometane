package jp.co.developersb.controller.chapter3_controller;

import jp.co.developersb.dto.chapter3_dto.CalcForm;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chapter3-exercise")
public class ExerciseController3 {
    /*
     3-1.Controller 練習問題用コード
    */

    /* -- no5_@RestController 練習問題1 --*/
    /* -- コードを追加する -- */

    /* -- no9_@RequestParam 練習問題2 --*/
    /* -- コードを追加する -- */

    /* -- no12_DTO 練習問題3 --*/
    @GetMapping("/calc-dto")
    public String calcDto(CalcForm form) {
        return form.a() + " * " + form.b()  + "は" + form.a() * form.b() + "になります。";
    }


}

