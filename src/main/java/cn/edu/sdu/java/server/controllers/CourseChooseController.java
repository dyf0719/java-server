package cn.edu.sdu.java.server.controllers;

import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.payload.response.OptionItemList;
import cn.edu.sdu.java.server.services.CourseChooseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/courseChoose")
public class CourseChooseController {
    private final CourseChooseService courseChooseService;
    public CourseChooseController(CourseChooseService courseChooseService){this.courseChooseService = courseChooseService;}

    @PostMapping("/getStudentItemOptionList")
    public OptionItemList getStudentItemOptionList(@Valid @RequestBody DataRequest dataRequest) {
        return courseChooseService.getStudentItemOptionList(dataRequest);
    }

    @PostMapping("/getCourseItemOptionList")
    public OptionItemList getCourseItemOptionList(@Valid @RequestBody DataRequest dataRequest) {
        return courseChooseService.getCourseItemOptionList(dataRequest);
    }

    @PostMapping("/getCourseChooseList")
    public DataResponse getCourseChooseList(@Valid @RequestBody DataRequest dataRequest) {
        return courseChooseService.getCourseChooseList(dataRequest);
    }
    @PostMapping("/courseChooseSave")
    public DataResponse courseChooseSave(@Valid @RequestBody DataRequest dataRequest) {
        return courseChooseService.courseChooseSave(dataRequest);
    }
    @PostMapping("/courseChooseDelete")
    public DataResponse courseChooseDelete(@Valid @RequestBody DataRequest dataRequest) {
        return courseChooseService.courseChooseDelete(dataRequest);
    }
}
