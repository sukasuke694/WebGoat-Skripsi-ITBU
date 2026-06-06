/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.sqlinjection.advanced;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class SqlInjectionQuizTest extends LessonTest {

  @Test
  void allCorrectAnswersShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/SqlInjectionAdvanced/quiz")
                .param("question_0_solution", "Solution 4")
                .param("question_1_solution", "Solution 3")
                .param("question_2_solution", "Solution 2")
                .param("question_3_solution", "Solution 3")
                .param("question_4_solution", "Solution 4"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void oneWrongAnswerShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/SqlInjectionAdvanced/quiz")
                .param("question_0_solution", "Solution 1")
                .param("question_1_solution", "Solution 3")
                .param("question_2_solution", "Solution 2")
                .param("question_3_solution", "Solution 3")
                .param("question_4_solution", "Solution 4"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void allWrongAnswersShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/SqlInjectionAdvanced/quiz")
                .param("question_0_solution", "Solution 1")
                .param("question_1_solution", "Solution 1")
                .param("question_2_solution", "Solution 1")
                .param("question_3_solution", "Solution 1")
                .param("question_4_solution", "Solution 1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void getResultsShouldReturnArray() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/SqlInjectionAdvanced/quiz"))
        .andExpect(status().isOk());
  }
}
