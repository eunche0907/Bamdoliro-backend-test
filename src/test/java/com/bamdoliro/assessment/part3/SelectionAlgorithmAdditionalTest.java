package com.bamdoliro.assessment.part3;

import com.bamdoliro.assessment.problems.Candidate;
import com.bamdoliro.assessment.problems.SelectionAlgorithm;
import com.bamdoliro.assessment.problems.SelectionResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SelectionAlgorithmAdditionalTest {

    private static List<String> numbers(List<Candidate> candidates) {
        return candidates.stream().map(Candidate::applicantNumber).toList();
    }

    @Test
    @DisplayName("지원자가 없으면 합격자와 불합격자 모두 비어 있다")
    void emptyCandidates() {
        SelectionResult result = SelectionAlgorithm.select(List.of(), 3, 1);

        assertEquals(List.of(), result.passed());
        assertEquals(List.of(), result.failed());
    }

    @Test
    @DisplayName("점수가 같으면 접수번호 오름차순으로 심사한다")
    void sameScoreIsOrderedByApplicantNumber() {
        List<Candidate> candidates = List.of(
                new Candidate("G0003", 90, true),
                new Candidate("G0001", 90, true),
                new Candidate("G0002", 90, true)
        );

        SelectionResult result = SelectionAlgorithm.select(candidates, 1, 0);

        assertEquals(List.of("G0001", "G0002", "G0003"), numbers(result.passed()));
    }

    @Test
    @DisplayName("타지역 한도가 0 이하면 타지역 지원자는 합격하지 않는다")
    void nonPositiveOtherRegionLimit() {
        List<Candidate> candidates = List.of(
                new Candidate("G0001", 100, false),
                new Candidate("G0002", 90, true)
        );

        SelectionResult result = SelectionAlgorithm.select(candidates, 1, -1);

        assertEquals(List.of("G0002"), numbers(result.passed()));
        assertEquals(List.of("G0001"), numbers(result.failed()));
    }
}
