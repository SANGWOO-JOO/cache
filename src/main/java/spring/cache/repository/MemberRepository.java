package spring.cache.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring.cache.entity.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    
}