/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.idor;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class IDORDiffAttributesTest extends LessonTest {

  @Test
  void correctAttributesShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/diff-attributes")
                .param("attributes", "userid,role"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void correctAttributesReversedOrderShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/diff-attributes")
                .param("attributes", "role,userid"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void wrongAttributesShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/diff-attributes")
                .param("attributes", "name,color"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void singleAttributeShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/diff-attributes")
                .param("attributes", "userid"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}
