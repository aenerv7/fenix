/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/. */

package org.mozilla.fenix.tabgroups

import kotlinx.coroutines.flow.first
import mozilla.components.feature.tabgroups.storage.repository.TabGroupRepository

class TabGroupLinkUseCases(private val tabGroupRepository: TabGroupRepository) {
    suspend fun isTabInGroup(tabId: String): Boolean =
        tabGroupRepository.tabGroupDataFlow.first().tabGroupAssignments.containsKey(tabId)

    suspend fun addTabToParentGroup(parentTabId: String, tabId: String) {
        val groupId = tabGroupRepository.tabGroupDataFlow.first().tabGroupAssignments[parentTabId] ?: return

        tabGroupRepository.addTabGroupAssignment(
            tabId = tabId,
            tabGroupId = groupId,
        )
    }
}
