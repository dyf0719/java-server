package cn.edu.sdu.java.server.repositorys;

import cn.edu.sdu.java.server.models.Course;
import cn.edu.sdu.java.server.models.CourseChoose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseChooseRepository extends JpaRepository<CourseChoose,Integer> {
    List<CourseChoose> findByStudentPersonId(Integer personId);
    @Query(value="from CourseChoose where (?1=0 or student.personId=?1) and (?2=0 or course.courseId=?2)" )
    List<CourseChoose> findByStudentCourse(Integer personId, Integer courseId);

    @Query(value="from CourseChoose where student.personId=?1 and (?2=0 or course.name like %?2%)" )
    List<CourseChoose> findByStudentCourse(Integer personId, String courseName);

}
