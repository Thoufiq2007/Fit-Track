package com.fittrack.repository;
import com.fittrack.entity.Member;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MemberRepository extends JpaRepository<Member, Long> {
  
}
