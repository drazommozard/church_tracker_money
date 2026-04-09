package dan.nyaks.church_trackerdan.service;

import dan.nyaks.church_trackerdan.model.Contribution;
import dan.nyaks.church_trackerdan.repository.ContributionRepository;
import dan.nyaks.church_trackerdan.ResourceNotFoundException; // Reuse your custom error!
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContributionService {

    private final ContributionRepository contributionRepository;

    public ContributionService(ContributionRepository contributionRepository) {
        this.contributionRepository = contributionRepository;
    }

    public List<Contribution> getAllContributions() {
        return contributionRepository.findAll();
    }

    public Contribution addContribution(Contribution contribution) {
        return contributionRepository.save(contribution);
    }

    public Double getTotalAmount() {
        return contributionRepository.sumAllContributions();
    }

    public List<Contribution> getContributionsByMember(Long memberId) {
        return contributionRepository.findByMemberId(memberId);
    }

    public Contribution updateContribution(Long id, Contribution contribution) {
        // We set the ID here to ensure we update the correct row
        contribution.setId(id);

        // Optional: specific check if it exists before saving,
        // but .save() works fine for now.
        return contributionRepository.save(contribution);
    }

    public void deleteContribution(Long id) {
        if (!contributionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contribution not found with id: " + id);
        }
        contributionRepository.deleteById(id);
    }
}