// MongoDB container initialization: load the supplied Extended JSON seed data once.
const approvalDb = db.getSiblingDB('approval_flow_db');
const users = EJSON.parse(cat('/seed/users.json'));
const requests = EJSON.parse(cat('/seed/requests.json'));

if (approvalDb.users.countDocuments() === 0) {
  approvalDb.users.insertMany(users);
  print(`Seeded ${users.length} users`);
} else {
  print('Users collection already contains data; skipping seed');
}

if (approvalDb.requests.countDocuments() === 0) {
  approvalDb.requests.insertMany(requests);
  print(`Seeded ${requests.length} requests`);
} else {
  print('Requests collection already contains data; skipping seed');
}
