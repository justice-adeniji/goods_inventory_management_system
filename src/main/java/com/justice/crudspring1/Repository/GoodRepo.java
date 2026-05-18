package com.justice.crudspring1.Repository;

import com.justice.crudspring1.Model.Good;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GoodRepo extends JpaRepository<Good, Integer> {

    @Query("SELECT g FROM Good g WHERE g.name LIKE %?1% OR g.category LIKE %?1%")
    List<Good> searchGoods(String keyword);
}


