package com.bamdoliro.assessment.problems;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SelectionAlgorithm {

    /**
     * 파트 3-1. 규칙은 README.md 의 "파트 3-1" 절을 참고한다.
     *
     * @param candidates       지원자 목록 (정렬되어 있지 않을 수 있고, 이 메서드가 수정하면 안 된다)
     * @param quota            선발 정원
     * @param otherRegionLimit 부산 외 지역 지원자를 합격시킬 수 있는 최대 인원
     */
    public static SelectionResult select(List<Candidate> candidates, int quota, int otherRegionLimit) {
        List<Candidate> sortedCandidates = new ArrayList<>(candidates);
        sortedCandidates.sort(
                Comparator.comparingDouble(Candidate::score)
                        .reversed()
                        .thenComparing(Candidate::applicantNumber)
        );

        List<Candidate> passed = new ArrayList<>();
        List<Candidate> failed = new ArrayList<>();

        if (sortedCandidates.isEmpty()) {
            return new SelectionResult(passed, failed);
        }

        if (quota <= 0) {
            failed.addAll(sortedCandidates);
            return new SelectionResult(passed, failed);
        }

        int cutoffIndex = Math.min(quota, sortedCandidates.size()) - 1;
        double cutoffScore = sortedCandidates.get(cutoffIndex).score();
        int remainingQuota = quota;
        int remainingOtherRegionLimit = otherRegionLimit;

        for (Candidate candidate : sortedCandidates) {
            if (remainingQuota > 0) {
                if (candidate.busan()) {
                    passed.add(candidate);
                    remainingQuota--;
                } else if (remainingOtherRegionLimit > 0) {
                    passed.add(candidate);
                    remainingQuota--;
                    remainingOtherRegionLimit--;
                } else {
                    failed.add(candidate);
                }
            } else if (Double.compare(candidate.score(), cutoffScore) == 0) {
                passed.add(candidate);
            } else {
                failed.add(candidate);
            }
        }

        return new SelectionResult(passed, failed);
    }
}
