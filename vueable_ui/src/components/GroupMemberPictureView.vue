<template> 


    <div>
        <div class="row card-container">
            <div class="col groupMember-card" v-for="groupMember in groupMembers" :key="groupMember.groupMemberId">
                <div class="groupMember-info">
                
                         <div class="groupMember-image">
                            <img :src="require('@/assets/a01.png')" alt="GroupMember image" class="groupMember-img" />
                        </div>

        		<div class="groupMember-name"><a :href="'#groupMember/' +  groupMember.groupMemberId"  target="_blank" class="groupMember-link">{{ groupMember.joinedDate }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        groupMembers: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.groupMember-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.groupMember-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.groupMember-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.groupMember-info {
    margin-top: 0px;
}

.groupMember-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.groupMember-details p {
    margin-top: 0px;
    text-align: left;
}

.groupMember-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.groupMember-image {
	height: 200px;

}

.groupMember-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
