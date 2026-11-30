package uk.gov.justice.digital.hmpps.nomisuserrolesapi.jpa

enum class AccountProfile {
  TAG_GENERAL,
  TAG_ADMIN,
  TAG_SYSTEM, // Legacy NOMIS system account, but will be treated as an ADMIN account for the purposes of this API
}
