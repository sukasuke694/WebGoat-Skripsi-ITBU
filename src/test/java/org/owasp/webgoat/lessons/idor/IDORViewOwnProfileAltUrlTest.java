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

class IDORViewOwnProfileAltUrlTest extends LessonTest {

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
  void correctAltUrlShouldSucceed() throws Exception {
    MockHttpSession session = loginAsTom();

    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/profile/alt-path")
                .session(session)
                .param("url", "WebGoat/IDOR/profile/2342384"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void wrongAltUrlShouldFail() throws Exception {
    MockHttpSession session = loginAsTom();

    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/profile/alt-path")
                .session(session)
                .param("url", "WebGoat/IDOR/profile/wrong"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void altUrlWithoutLoginShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/profile/alt-path")
                .param("url", "WebGoat/IDOR/profile/2342384"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}
