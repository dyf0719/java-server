package cn.edu.sdu.java.server.services;

import cn.edu.sdu.java.server.models.Course;
import cn.edu.sdu.java.server.models.CourseChoose;
import cn.edu.sdu.java.server.models.Score;
import cn.edu.sdu.java.server.models.Student;
import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.payload.response.OptionItem;
import cn.edu.sdu.java.server.payload.response.OptionItemList;
import cn.edu.sdu.java.server.repositorys.CourseChooseRepository;
import cn.edu.sdu.java.server.repositorys.CourseRepository;
import cn.edu.sdu.java.server.repositorys.ScoreRepository;
import cn.edu.sdu.java.server.repositorys.StudentRepository;
import cn.edu.sdu.java.server.util.CommonMethod;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CourseChooseService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final CourseChooseRepository courseChooseRepository;
    private final ScoreRepository scoreRepository;

    public CourseChooseService(CourseRepository courseRepository,StudentRepository studentRepository,CourseChooseRepository courseChooseRepository,ScoreRepository scoreRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.courseChooseRepository = courseChooseRepository;
        this.scoreRepository = scoreRepository;
    }

    public OptionItemList getStudentItemOptionList(DataRequest dataRequest) {
        List<Student> sList = studentRepository.findStudentListByNumName("");  //数据库查询操作
        List<OptionItem> itemList = new ArrayList<>();
        for (Student s : sList) {
            itemList.add(new OptionItem( s.getPersonId(),s.getPersonId()+"", s.getPerson().getNum()+"-"+s.getPerson().getName()));
        }
        return new OptionItemList(0, itemList);
    }

    public OptionItemList getCourseItemOptionList(DataRequest dataRequest) {
        List<Course> sList = courseRepository.findAll();  //数据库查询操作
        List<OptionItem> itemList = new ArrayList<>();
        for (Course c : sList) {
            itemList.add(new OptionItem(c.getCourseId(),c.getCourseId()+"", c.getNum()+"-"+c.getName()));
        }
        return new OptionItemList(0, itemList);
    }

    public DataResponse getCourseChooseList(DataRequest dataRequest) {
        Integer personId = CommonMethod.getPersonId();
        if(personId == null || personId == 1)
            personId = 0;
        Integer courseId = dataRequest.getInteger("courseId");
        if(courseId == null)
            courseId = 0;
        List<CourseChoose> ccList = courseChooseRepository.findByStudentCourse(personId, courseId);  //数据库查询操作
        List<Map<String,Object>> dataList = new ArrayList<>();
        Map<String,Object> m;
        for (CourseChoose cc : ccList) {
            m = new HashMap<>();
            m.put("courseChooseId", cc.getCourseChooseId()+"");
            m.put("personId",cc.getStudent().getPersonId()+"");
            m.put("courseId",cc.getCourse().getCourseId()+"");
            m.put("studentNum",cc.getStudent().getPerson().getNum());
            m.put("studentName",cc.getStudent().getPerson().getName());
            m.put("className",cc.getStudent().getClassName());
            m.put("courseNum",cc.getCourse().getNum());
            m.put("courseName",cc.getCourse().getName());
            m.put("credit",""+cc.getCourse().getCredit());
            dataList.add(m);
        }
        return CommonMethod.getReturnData(dataList);
    }

    public DataResponse courseChooseSave(DataRequest dataRequest) {
        Integer personId = dataRequest.getInteger("personId");
        if(personId == null){
            personId = CommonMethod.getPersonId();
        }
        Integer courseId = dataRequest.getInteger("courseId");
        Integer courseChooseId = dataRequest.getInteger("courseChooseId");
        Optional<CourseChoose> occ;
        CourseChoose cc = null;
        if(courseChooseId != null) {
            occ= courseChooseRepository.findById(courseChooseId);
            if(occ.isPresent())
                cc = occ.get();
        }
        if(cc == null) {
            cc = new CourseChoose();
            cc.setStudent(studentRepository.findById(personId).get());
            cc.setCourse(courseRepository.findById(courseId).get());
        }
        courseChooseRepository.save(cc);
        return CommonMethod.getReturnMessageOK();
    }

    public DataResponse courseChooseDelete(DataRequest dataRequest) {
        Integer courseId = dataRequest.getInteger("courseId");
        Integer personId = dataRequest.getInteger("personId");
        if(personId == null){
            personId = CommonMethod.getPersonId();
        }
        if(personId == 1){
            personId = 0;
        }
        List<CourseChoose> lcc;
        List<Score> ls;

        lcc= courseChooseRepository.findByStudentCourse(personId,courseId);
        if(!lcc.isEmpty()) {
            ls = scoreRepository.findByStudentCourse(personId,courseId);
            if(!ls.isEmpty()){
                for(Score score : ls){
                    scoreRepository.delete(score);
                }
            }
            for(CourseChoose cc :lcc){
                courseChooseRepository.delete(cc);
            }
        }
        return CommonMethod.getReturnMessageOK();
    }
}
