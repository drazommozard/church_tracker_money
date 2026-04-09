package dan.nyaks.church_trackerdan.controller;

import dan.nyaks.church_trackerdan.model.Contribution;
import dan.nyaks.church_trackerdan.service.ContributionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contributions")
public class ContributionController {

    private final ContributionService contributionService;

    // Inject Service instead of Repository
    public ContributionController(ContributionService contributionService) {
        this.contributionService = contributionService;
    }

    @GetMapping
    public List<Contribution> findAll() {
        return contributionService.getAllContributions();
    }

    @PostMapping
    public Contribution save(@Valid @RequestBody Contribution contribution) {
        return contributionService.addContribution(contribution);
    }

    @GetMapping("/total")
    public Double getTotalContributions() {
        return contributionService.getTotalAmount();
    }

    @GetMapping("/member/{id}")
    public List<Contribution> findByMemberId(@PathVariable Long id) {
        return contributionService.getContributionsByMember(id);
    }

    @PutMapping("/{id}")
    public Contribution updateContribution(@PathVariable Long id, @RequestBody Contribution contribution) {
        return contributionService.updateContribution(id, contribution);
    }

    @DeleteMapping("/{id}")
    public void deleteContribution(@PathVariable Long id) {
        contributionService.deleteContribution(id);
    }
}