package kakaomap.controller;

import kakaomap.dto.assignment.CreateAssignmentDto;
import kakaomap.entity.Assignment;
import kakaomap.service.MemberAssignmentService.MemberAssignmentService;
import kakaomap.service.assignment.AssignmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/api/assignment")
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final MemberAssignmentService memberAssignmentService;

    public AssignmentController(AssignmentService assignmentService, MemberAssignmentService memberAssignmentService) {
        this.assignmentService = assignmentService;
        this.memberAssignmentService = memberAssignmentService;
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("createAssignmentDto", new CreateAssignmentDto(null,LocalDateTime.now(),null,null));
        return "create-assignment";
    }

    @PostMapping
    public String createAssignment(@ModelAttribute CreateAssignmentDto dto) {
        assignmentService.createAssignment(dto.dtoConvertEntity());
        return "redirect:/api/assignment";
    }

    @GetMapping
    public String listAssignments(Model model) {
        model.addAttribute("assignments", assignmentService.getAllAssignments());
        return "assignments";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Assignment assignment = assignmentService.findByIdWithPessimisticLock(id);
        model.addAttribute("assignment", assignment);
        return "edit-assignment";
    }

    @PatchMapping("/{id}/edit")
    public String editAssignment(@PathVariable Long id, @RequestParam String assignmentName, @RequestParam String assignmentTime, @RequestParam String message) {
        assignmentService.editAssignment(id, assignmentName, LocalDateTime.parse(assignmentTime), message);
        return "redirect:/api/assignment";
    }

    @PostMapping("/{id}/delete")
    public String deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return "redirect:/api/assignment";
    }

    @PostMapping("/{assignmentId}/join")
    public String joinAssignment(@PathVariable Long assignmentId, @RequestParam Long memberId) {
        memberAssignmentService.linkMemberAndAssignment(memberId, assignmentId);
        return "redirect:/api/assignment";
    }

    @GetMapping("/{memberId}/join")
    public String viewAssignment(@PathVariable Long memberId, Model model) {
        model.addAttribute("assignments", memberAssignmentService.viewAssignment(memberId));
        model.addAttribute("memberId", memberId);
        return "member-assignments";
    }

    @DeleteMapping("/{assignmentId}/join")
    public String deleteAssignment(@PathVariable Long assignmentId, @RequestParam Long memberId) {
        memberAssignmentService.deleteMemberAssignment(memberId, assignmentId);

        return "redirect:/api/assignment/" + memberId + "/join";
    }
}

