/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.securepasswords;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class SecurePasswordsAssignmentTest extends LessonTest {

  @Test
  void strongPasswordShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/SecurePasswords/assignment")
                .param("password", "zQ!6vl^9xH#kR2fT&mW5"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void weakPasswordShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/SecurePasswords/assignment")
                .param("password", "password"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void simplePasswordShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/SecurePasswords/assignment")
                .param("password", "123456"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void calculateTimeShouldFormatCorrectly() {
    String result = SecurePasswordsAssignment.calculateTime(90061);
    assertThat(result).contains("years").contains("days").contains("hours").contains("minutes");
  }

  @Test
  void calculateTimeZeroSecondsShouldReturnAllZeros() {
    String result = SecurePasswordsAssignment.calculateTime(0);
    assertThat(result).startsWith("0 years");
  }
}
