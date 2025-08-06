package kakaomap.AssignmentTest;


import jakarta.transaction.Transactional;
import kakaomap.entity.Assignment;
import kakaomap.entity.Member;
import kakaomap.entity.UserRole;
import kakaomap.repository.AssignmentRepository;
import kakaomap.repository.MemberRepository;
import kakaomap.service.MemberAssignmentService.MemberAssignmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.DisplayName;


@SpringBootTest
public class AssignmentTest {

    @Autowired
    private MemberAssignmentService memberAssignmentService;
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private AssignmentRepository assignmentRepository;

    @Test
    @DisplayName("100명이 동시에 정원 10명인 과제에 참여하면, 정원이 초과되는 버그가 발생한다")
    void concurrencyTest() throws InterruptedException {

        Member member = memberRepository.save(new Member("testUser", "1234", "test@test.com", UserRole.USER));
        Long maxAttendees = 10L;
        Assignment assignment = assignmentRepository.save(new Assignment("선착순 과제", LocalDateTime.now(), "빠르게!", maxAttendees));

        int threadCount = 100;
        ExecutorService executorService = Executors.newFixedThreadPool(32);
        CountDownLatch latch = new CountDownLatch(threadCount);


        for (int i = 0; i < threadCount; i++) {
            executorService.submit(() -> {
                try {
                    memberAssignmentService.linkMemberAndAssignment(member.getId(), assignment.getId());
                } catch (Exception e) {

                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();


        Assignment finalAssignment = assignmentRepository.findByIdWithMemberAssignments(assignment.getId())
                .orElseThrow(() -> new RuntimeException("과제를 찾을 수 없습니다."));

        System.out.println("최종 참여 인원: " + finalAssignment.getMemberAssignments().size());

        assertThat(finalAssignment.getMemberAssignments().size()).isEqualTo(maxAttendees.intValue());
    }
}