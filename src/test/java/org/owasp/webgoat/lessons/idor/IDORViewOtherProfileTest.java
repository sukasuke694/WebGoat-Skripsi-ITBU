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
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class IDORViewOtherProfileTest extends LessonTest {

  private MockHttpSession loginAsTom() throws Exception {
    MvcResult loginResult =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/IDOR/login")
                    .param("username", "tom")
                    .param("password", "cat"))
            .andExpect(status().isOk())
            .andReturn();
    return (MockHttpSession) loginResult.getRequest().getSession();
  }

  @Test
  void viewBillProfileAsTomShouldSucceed() throws Exception {
    MockHttpSession session = loginAsTom();

    mockMvc
        .perform(MockMvcRequestBuilders.get("/IDOR/profile/2342388").session(session))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void viewOwnProfileAsTomShouldFail() throws Exception {
    MockHttpSession session = loginAsTom();

    mockMvc
        .perform(MockMvcRequestBuilders.get("/IDOR/profile/2342384").session(session))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void viewProfileWithoutLoginShouldFail() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/IDOR/profile/2342388"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void viewNonExistentProfileShouldFail() throws Exception {
    MockHttpSession session = loginAsTom();

    mockMvc
        .perform(MockMvcRequestBuilders.get("/IDOR/profile/9999999").session(session))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}
