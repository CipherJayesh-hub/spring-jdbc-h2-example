package com.ghostgrid.SpringJDBCEx.dao;

import com.ghostgrid.SpringJDBCEx.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {
    private JdbcTemplate jdbc;
    public JdbcTemplate getJdbc() {
        return jdbc;
    }
    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }




    public void save(Student s) {
        String sql = "Insert into student (name,rollNo,marks) VALUES (?,?,?)";
        int rows = jdbc.update(sql,s.getName(),s.getRollNo(),s.getMarks());
        System.out.println(rows + "Affected");
    }

    public List<Student> findAll() {

        List<Student> students = new ArrayList<>();
        String sql = "select * from student";
        RowMapper<Student> mapper = (rs,rowNum) -> {
            Student s = new Student();
            s.setName(rs.getString("name"));
            s.setRollNo(rs.getInt("rollNo"));
            s.setMarks(rs.getInt("marks"));
            return s;
        };
        return jdbc.query(sql,mapper);
    }
}
