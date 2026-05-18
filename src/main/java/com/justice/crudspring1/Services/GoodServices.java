package com.justice.crudspring1.Services;

import com.justice.crudspring1.Model.Good;
import com.justice.crudspring1.Repository.GoodRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoodServices {

    @Autowired
    private GoodRepo repo;

    public List<Good> viewAllGoods(){
        return repo.findAll();
    }
    public Good viewGoodById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Good saveGood(Good good) {
        return repo.save(good);
    }

    public void delGood(Integer id){
        repo.deleteById(id);
    }

    public List<Good> search(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return repo.searchGoods(keyword);
        }
        return repo.findAll();
    }


    // private StudentRepo repo;

    // public List<Good> viewAllStudents() {
    //     return repo.findAll();
    // }

    // public Good viewStudentsById(Integer id) {
    //     return repo.findById(id).get();
    // }

    // public Good saveStudent(Good student) {
    //     return repo.save(student);
    // }

    // public void delStudent(Integer id) {
    //     repo.deleteById(id);
    // }
}

