package com.example

import org.junit.Assert.*
import org.junit.Test

class ValidationTest {
    @Test fun registrationValidation() {
        assertNull(validateRegistration("Demo", "9876543210", "abcdef"))
        assertNotNull(validateRegistration(" ", "9876543210", "abcdef"))
        assertNotNull(validateRegistration("Demo", "123456789a", "abcdef"))
        assertNotNull(validateRegistration("Demo", "9876543210", "short"))
    }

    @Test fun candidateValidation() {
        assertNull(validateCandidate("Demo", "9876543210", "18", "1234"))
        assertNotNull(validateCandidate("Demo", "9876543210", "17", "1234"))
        assertNotNull(validateCandidate("Demo", "9876543210", "abc", "1234"))
        assertNotNull(validateCandidate("Demo", "9876543210", "121", "1234"))
        assertNotNull(validateCandidate("Demo", "9876543210", "18", "12ab"))
        assertNotNull(validateCandidate("Demo", "9876543210", "18", "123"))
    }

    @Test fun scoreUsesOnlyCompleteMatchingLocations() {
        val a = initialCandidates[0]
        val b = initialCandidates[1]
        assertEquals(100, calculateLocalScore(a, b))
        assertEquals(0, calculateLocalScore(a, b.copy(zila = "")))
        assertEquals(25, calculateLocalScore(a, b.copy(prakhand = "Elsewhere")))
        assertEquals(calculateLocalScore(a, b), calculateLocalScore(a, b.copy(caste = "different")))
    }
}
