package spring.cache.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import spring.cache.entity.Member;
import spring.cache.repository.MemberRepository;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
    
    private final MemberRepository memberRepository;
    
    /**
     * Look-aside 캐싱 전략 - @Cacheable 사용
     * 존재하는 Member만 캐시하고, 존재하지 않는 경우는 캐시하지 않음
     */
    @Cacheable(value = "members", key = "#id", unless = "#result == null")
//    @Cacheable(value = "members", key = "#id", unless = "#result.isEmpty()")
    public Member getMemberById(Long id) {
        log.info("DB에서 회원 정보를 조회합니다. ID: {}", id);
        
        // Simulate database query delay to demonstrate caching benefit
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        log.info("DB<UNK> <UNK> <UNK> <UNK>. ID: {}", id);

        return memberRepository.findById(id).orElse(null);
    }
    
    /**
     * 캐시 무효화 - 회원 정보 삭제 시 사용
     */
    @CacheEvict(value = "members", key = "#id")
    public void evictMemberCache(Long id) {
        log.info("회원 캐시를 무효화합니다. ID: {}", id);
    }
    
    /**
     * 캐시 업데이트 - 회원 정보 수정 시 사용
     */
    @CachePut(value = "members", key = "#member.id", unless = "#result == null")
    public Member updateMemberCache(Member member) {
        log.info("회원 캐시를 업데이트합니다. ID: {}", member.getId());
//        return member;
        return member;
    }
    
    /**
     * 전체 회원 캐시 무효화
     */
    @CacheEvict(value = "members", allEntries = true)
    public void evictAllMemberCache() {
        log.info("모든 회원 캐시를 무효화합니다.");
    }
}